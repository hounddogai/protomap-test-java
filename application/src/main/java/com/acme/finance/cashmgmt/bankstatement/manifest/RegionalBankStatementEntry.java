package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a regional bank statement entry and its current status. */
public final class RegionalBankStatementEntry {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final int graceDays;
    private final int limit;
    private final boolean approved;
    private RegionalBankStatementEntryStatus status;

    public RegionalBankStatementEntry(
            String code,
            String name,
            int durationMinutes,
            int graceDays,
            int limit,
            boolean approved,
            RegionalBankStatementEntryStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.graceDays = graceDays;
        this.limit = limit;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isApproved() {
        return approved;
    }

    public RegionalBankStatementEntryStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalBankStatementEntryStatus status) {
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

    public boolean canMoveTo(RegionalBankStatementEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(RegionalBankStatementEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional bank statement entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) limit + (double) graceDays) * 100.0) / 100.0;
    }

    public RegionalBankStatementEntry copy() {
        return new RegionalBankStatementEntry(code, name, durationMinutes, graceDays, limit, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
