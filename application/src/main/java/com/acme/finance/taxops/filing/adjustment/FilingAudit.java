package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.text.Text;

/** A filing audit as the filing team keeps it. */
public final class FilingAudit {
    private final String code;
    private final String title;
    private final String glAccount;
    private final String notes;
    private final int priority;
    private FilingAuditStatus status;

    public FilingAudit(
            String code,
            String title,
            String glAccount,
            String notes,
            int priority,
            FilingAuditStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.notes = notes;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getNotes() {
        return notes;
    }

    public int getPriority() {
        return priority;
    }

    public FilingAuditStatus getStatus() {
        return status;
    }

    public void setStatus(FilingAuditStatus status) {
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

    public boolean canMoveTo(FilingAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FilingAuditStatus.DONE || next == FilingAuditStatus.FAILED;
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

    public void moveTo(FilingAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public FilingAudit copy() {
        return new FilingAudit(code, title, glAccount, notes, priority, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
