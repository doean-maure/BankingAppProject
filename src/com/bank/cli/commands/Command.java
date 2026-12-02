package com.bank.cli.commands;

public interface Command {
    void execute();
    String getDescription();
}
