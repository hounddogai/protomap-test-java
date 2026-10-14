package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.text.Text;

/** A legacy distribution snapshot. Its code is unique within a tenant. */
public final class LegacyDistributionSnapshot {
    private final String code;
    private final String label;
    private final int sequence;
    private final String fiscalPeriod;
    private final double cost;
    private final String currency;
    private final String source;
    private final int retries;
    private final String description;
    private final String contactEmail;
    private final String title;
    private LegacyDistributionSnapshotStatus status;

    public LegacyDistributionSnapshot(
            String code,
            String label,
            int sequence,
            String fiscalPeriod,
            double cost,
            String currency,
            String source,
            int retries,
            String description,
            String contactEmail,
            String title,
            LegacyDistributionSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.fiscalPeriod = fiscalPeriod;
        this.cost = cost;
        this.currency = currency;
        this.source = source;
        this.retries = retries;
        this.description = description;
        this.contactEmail = contactEmail;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getCost() {
        return cost;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSource() {
        return source;
    }

    public int getRetries() {
        return retries;
    }

    public String getDescription() {
        return description;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getTitle() {
        return title;
    }

    public LegacyDistributionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyDistributionSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyDistributionSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LegacyDistributionSnapshotStatus.WARMING || next == LegacyDistributionSnapshotStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyDistributionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy distribution snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy distribution snapshot", code);
    }

    public double netTotal() {
        return Math.round((double) retries * cost * 100.0) / 100.0;
    }

    public LegacyDistributionSnapshot copy() {
        return new LegacyDistributionSnapshot(
                code,
                label,
                sequence,
                fiscalPeriod,
                cost,
                currency,
                source,
                retries,
                description,
                contactEmail,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
