package com.fw.codeeditor.editor;

import com.fw.codeeditor.constants.AppConstants;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.nio.file.Path;
import javax.swing.JFrame;

public class EditorFrame extends JFrame {

  private Path path;

  public EditorFrame(Path path) {
    super(AppConstants.APP_NAME);
    this.path = path;
    setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
    setSize(AppConstants.APP_WIDTH, AppConstants.APP_HEIGHT);
    setLocationRelativeTo(null);
    addWindowListener(
        new WindowAdapter() {
          @Override
          public void windowClosing(WindowEvent e) {
            if (confirmCloseAll()) {
              dispose();
              System.exit(0);
            }
          }
        });
  }

  private boolean confirmCloseAll() {
    return true;
  }
}
