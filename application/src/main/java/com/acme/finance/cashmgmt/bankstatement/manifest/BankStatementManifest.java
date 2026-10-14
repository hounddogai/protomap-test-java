package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a bank statement manifest and its current status. */
public final class BankStatementManifest {
    private final String code;
    private final String label;
    private final String glAccount;
    private final double cost;
    private final double threshold;
    private final double margin;
    private final double rate;
    private final double maximum;
    private final boolean archived;
    private BankStatementManifestStatus status;

    public BankStatementManifest(
            String code,
            String label,
            String glAccount,
            double cost,
            double threshold,
            double margin,
            double rate,
            double maximum,
            boolean archived,
            BankStatementManifestStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.cost = cost;
        this.threshold = threshold;
        this.margin = margin;
        this.rate = rate;
        this.maximum = maximum;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCost() {
        return cost;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMargin() {
        return margin;
    }

    public double getRate() {
        return rate;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isArchived() {
        return archived;
    }

    public BankStatementManifestStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementManifestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == BankStatementManifestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "bank statement manifest", code);
    }

    public double effectiveVolume() {
        return Math.round((cost - threshold) * 100.0) / 100.0;
    }

    public BankStatementManifest copy() {
        return new BankStatementManifest(
                code,
                label,
                glAccount,
                cost,
                threshold,
                margin,
                rate,
                maximum,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
