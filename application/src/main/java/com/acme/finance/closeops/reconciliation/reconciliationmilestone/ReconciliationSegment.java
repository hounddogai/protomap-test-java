package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;

/** The record of a reconciliation segment and its current status. */
public final class ReconciliationSegment {
    private final String code;
    private final String title;
    private final String costCenter;
    private final String region;
    private final String locale;
    private final String externalRef;
    private int startsAt;
    private final double ceiling;
    private final String description;
    private final String ledgerCode;
    private final double maximum;
    private ReconciliationSegmentStatus status;

    public ReconciliationSegment(
            String code,
            String title,
            String costCenter,
            String region,
            String locale,
            String externalRef,
            int startsAt,
            double ceiling,
            String description,
            String ledgerCode,
            double maximum,
            ReconciliationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.region = region;
        this.locale = locale;
        this.externalRef = externalRef;
        this.startsAt = startsAt;
        this.ceiling = ceiling;
        this.description = description;
        this.ledgerCode = ledgerCode;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getRegion() {
        return region;
    }

    public String getLocale() {
        return locale;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getDescription() {
        return description;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getMaximum() {
        return maximum;
    }

    public ReconciliationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ReconciliationSegmentStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ReconciliationSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round((maximum - ceiling) * 100.0) / 100.0;
    }

    public ReconciliationSegment copy() {
        return new ReconciliationSegment(
                code,
                title,
                costCenter,
                region,
                locale,
                externalRef,
                startsAt,
                ceiling,
                description,
                ledgerCode,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
