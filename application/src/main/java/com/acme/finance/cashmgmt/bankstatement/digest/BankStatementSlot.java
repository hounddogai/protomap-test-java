package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;

/** One bank statement slot, with what the planners need to act on it. */
public final class BankStatementSlot {
    private final String code;
    private final String title;
    private final String notes;
    private final int valueDate;
    private int endsAt;
    private final double ceiling;
    private final int graceDays;
    private final String name;
    private final boolean archived;
    private BankStatementSlotStatus status;

    public BankStatementSlot(
            String code,
            String title,
            String notes,
            int valueDate,
            int endsAt,
            double ceiling,
            int graceDays,
            String name,
            boolean archived,
            BankStatementSlotStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.valueDate = valueDate;
        this.endsAt = endsAt;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.name = name;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public BankStatementSlotStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementSlotStatus status) {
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

    public boolean canMoveTo(BankStatementSlotStatus next) {
        switch (status) {
            case NEW -> {
                return next == BankStatementSlotStatus.QUEUED || next == BankStatementSlotStatus.DONE;
            }
            case QUEUED -> {
                return next == BankStatementSlotStatus.FAILED;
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

    public void moveTo(BankStatementSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "bank statement slot", code);
    }

    public double adjustedValue() {
        return Math.round((ceiling - (double) endsAt) * 100.0) / 100.0;
    }

    public BankStatementSlot copy() {
        return new BankStatementSlot(code, title, notes, valueDate, endsAt, ceiling, graceDays, name, archived, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
