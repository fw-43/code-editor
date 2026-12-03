package com.fw.codeeditor.editor;

import java.nio.file.Path;
import javax.swing.SwingUtilities;

public class CodeEditor {

  public static void main(String[] args) {
    Path start = args.length > 0 ? Path.of(args[0]) : Path.of(System.getProperty("user.dir"));
    SwingUtilities.invokeLater(() -> new EditorFrame(start).setVisible(true));
  }
}
