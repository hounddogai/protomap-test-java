package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.text.Text;

/** A journal schedule. Its code is unique within a tenant. */
public final class JournalSchedule {
    private String code;
    private final String label;
    private final String country;
    private String glAccount;
    private final boolean pinned;
    private final int quantity;
    private JournalScheduleStatus status;

    public JournalSchedule(
            String code,
            String label,
            String country,
            String glAccount,
            boolean pinned,
            int quantity,
            JournalScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.glAccount = glAccount;
        this.pinned = pinned;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getQuantity() {
        return quantity;
    }

    public JournalScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(JournalScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == JournalScheduleStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == JournalScheduleStatus.COMPLETED || next == JournalScheduleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public JournalSchedule copy() {
        return new JournalSchedule(code, label, country, glAccount, pinned, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
