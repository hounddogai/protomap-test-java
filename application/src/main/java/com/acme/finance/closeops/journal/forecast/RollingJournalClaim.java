package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;

/** A rolling journal claim as the journal team keeps it. */
public final class RollingJournalClaim {
    private final String code;
    private String title;
    private double budget;
    private final int valueDate;
    private String notes;
    private RollingJournalClaimStatus status;

    public RollingJournalClaim(
            String code,
            String title,
            double budget,
            int valueDate,
            String notes,
            RollingJournalClaimStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.valueDate = valueDate;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public RollingJournalClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RollingJournalClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingJournalClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingJournalClaimStatus.APPROVED || next == RollingJournalClaimStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == RollingJournalClaimStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingJournalClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling journal claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling journal claim", code);
    }

    public double effectiveExposure() {
        return Math.round((budget - (double) valueDate) * 100.0) / 100.0;
    }

    public RollingJournalClaim copy() {
        return new RollingJournalClaim(code, title, budget, valueDate, notes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
