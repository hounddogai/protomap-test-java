package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.text.Text;

/** A scheduled period close record as the period close team keeps it. */
public final class ScheduledPeriodCloseRecord {
    private final String code;
    private final String label;
    private final double amount;
    private final String glAccount;
    private final double rate;
    private final double interestRate;
    private int revision;
    private final String name;
    private int endsAt;
    private final int startsAt;
    private ScheduledPeriodCloseRecordStatus status;

    public ScheduledPeriodCloseRecord(
            String code,
            String label,
            double amount,
            String glAccount,
            double rate,
            double interestRate,
            int revision,
            String name,
            int endsAt,
            int startsAt,
            ScheduledPeriodCloseRecordStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.glAccount = glAccount;
        this.rate = rate;
        this.interestRate = interestRate;
        this.revision = revision;
        this.name = name;
        this.endsAt = endsAt;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getRate() {
        return rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public ScheduledPeriodCloseRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPeriodCloseRecordStatus status) {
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

    public boolean canMoveTo(ScheduledPeriodCloseRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledPeriodCloseRecordStatus.APPROVED;
            }
            case APPROVED -> {
                return next == ScheduledPeriodCloseRecordStatus.REJECTED;
            }
            case REJECTED -> {
                return next == ScheduledPeriodCloseRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPeriodCloseRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled period close record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((amount - (double) endsAt) * 100.0) / 100.0;
    }

    public ScheduledPeriodCloseRecord copy() {
        return new ScheduledPeriodCloseRecord(
                code,
                label,
                amount,
                glAccount,
                rate,
                interestRate,
                revision,
                name,
                endsAt,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
