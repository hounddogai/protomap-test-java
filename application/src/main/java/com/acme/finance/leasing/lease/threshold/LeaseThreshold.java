package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;

/** A lease threshold as the lease team keeps it. */
public final class LeaseThreshold {
    private final String code;
    private final String title;
    private final int batchSize;
    private final int graceDays;
    private final double budget;
    private final int retries;
    private final double exposure;
    private String notes;
    private String glAccount;
    private LeaseThresholdStatus status;

    public LeaseThreshold(
            String code,
            String title,
            int batchSize,
            int graceDays,
            double budget,
            int retries,
            double exposure,
            String notes,
            String glAccount,
            LeaseThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.graceDays = graceDays;
        this.budget = budget;
        this.retries = retries;
        this.exposure = exposure;
        this.notes = notes;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getBudget() {
        return budget;
    }

    public int getRetries() {
        return retries;
    }

    public double getExposure() {
        return exposure;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public LeaseThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LeaseThresholdStatus.GRANTED || next == LeaseThresholdStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LeaseThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LeaseThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) retries + (double) batchSize) * 100.0) / 100.0;
    }

    public LeaseThreshold copy() {
        return new LeaseThreshold(
                code,
                title,
                batchSize,
                graceDays,
                budget,
                retries,
                exposure,
                notes,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
