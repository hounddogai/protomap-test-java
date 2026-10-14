package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;

/** A manual bank statement rollup as the bank statement team keeps it. */
public final class ManualBankStatementRollup {
    private String code;
    private String name;
    private final String channel;
    private String externalRef;
    private final String notes;
    private final double amount;
    private ManualBankStatementRollupStatus status;

    public ManualBankStatementRollup(
            String code,
            String name,
            String channel,
            String externalRef,
            String notes,
            double amount,
            ManualBankStatementRollupStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.externalRef = externalRef;
        this.notes = notes;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getNotes() {
        return notes;
    }

    public double getAmount() {
        return amount;
    }

    public ManualBankStatementRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualBankStatementRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualBankStatementRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualBankStatementRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual bank statement rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public ManualBankStatementRollup copy() {
        return new ManualBankStatementRollup(code, name, channel, externalRef, notes, amount, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
