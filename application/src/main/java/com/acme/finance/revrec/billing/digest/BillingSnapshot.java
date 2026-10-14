package com.acme.finance.revrec.billing.digest;

import com.acme.finance.kit.text.Text;

/** The record of a billing snapshot and its current status. */
public final class BillingSnapshot {
    private final String code;
    private final String label;
    private int createdAt;
    private final String summary;
    private final String glAccount;
    private final String checksum;
    private final String fiscalPeriod;
    private final double fxRate;
    private final double amount;
    private final String name;
    private final String reviewer;
    private BillingSnapshotStatus status;

    public BillingSnapshot(
            String code,
            String label,
            int createdAt,
            String summary,
            String glAccount,
            String checksum,
            String fiscalPeriod,
            double fxRate,
            double amount,
            String name,
            String reviewer,
            BillingSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.summary = summary;
        this.glAccount = glAccount;
        this.checksum = checksum;
        this.fiscalPeriod = fiscalPeriod;
        this.fxRate = fxRate;
        this.amount = amount;
        this.name = name;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public BillingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(BillingSnapshotStatus status) {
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

    public boolean canMoveTo(BillingSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == BillingSnapshotStatus.DONE;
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

    public void moveTo(BillingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netValue() {
        return Math.round(((double) createdAt - amount) * 100.0) / 100.0;
    }

    public BillingSnapshot copy() {
        return new BillingSnapshot(
                code,
                label,
                createdAt,
                summary,
                glAccount,
                checksum,
                fiscalPeriod,
                fxRate,
                amount,
                name,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
