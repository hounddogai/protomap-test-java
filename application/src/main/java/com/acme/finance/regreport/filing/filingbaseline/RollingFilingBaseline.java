package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.text.Text;

/** A rolling filing baseline as the filing team keeps it. */
public final class RollingFilingBaseline {
    private String code;
    private final String label;
    private final double maximum;
    private String costCenter;
    private String ledgerCode;
    private final String description;
    private int startsAt;
    private int revision;
    private final String externalRef;
    private final String reviewer;
    private final boolean active;
    private RollingFilingBaselineStatus status;

    public RollingFilingBaseline(
            String code,
            String label,
            double maximum,
            String costCenter,
            String ledgerCode,
            String description,
            int startsAt,
            int revision,
            String externalRef,
            String reviewer,
            boolean active,
            RollingFilingBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.costCenter = costCenter;
        this.ledgerCode = ledgerCode;
        this.description = description;
        this.startsAt = startsAt;
        this.revision = revision;
        this.externalRef = externalRef;
        this.reviewer = reviewer;
        this.active = active;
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

    public double getMaximum() {
        return maximum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public RollingFilingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFilingBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingFilingBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingFilingBaselineStatus.CLOSED;
            }
            case PENDING -> {
                return next == RollingFilingBaselineStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == RollingFilingBaselineStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingFilingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling filing baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round(((double) revision - maximum) * 100.0) / 100.0;
    }

    public RollingFilingBaseline copy() {
        return new RollingFilingBaseline(
                code,
                label,
                maximum,
                costCenter,
                ledgerCode,
                description,
                startsAt,
                revision,
                externalRef,
                reviewer,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
