package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.text.Text;

/** A rolling provision summary. Its code is unique within a tenant. */
public final class RollingProvisionSummary {
    private final String code;
    private final String name;
    private final boolean approved;
    private final String contactEmail;
    private final String entityCode;
    private final int sequence;
    private final String reviewer;
    private final String segment;
    private int revision;
    private final int tenorDays;
    private RollingProvisionSummaryStatus status;

    public RollingProvisionSummary(
            String code,
            String name,
            boolean approved,
            String contactEmail,
            String entityCode,
            int sequence,
            String reviewer,
            String segment,
            int revision,
            int tenorDays,
            RollingProvisionSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.contactEmail = contactEmail;
        this.entityCode = entityCode;
        this.sequence = sequence;
        this.reviewer = reviewer;
        this.segment = segment;
        this.revision = revision;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getSequence() {
        return sequence;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSegment() {
        return segment;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public RollingProvisionSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingProvisionSummaryStatus status) {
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

    public boolean canMoveTo(RollingProvisionSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingProvisionSummaryStatus.GRANTED || next == RollingProvisionSummaryStatus.REVOKED;
            }
            case GRANTED -> {
                return next == RollingProvisionSummaryStatus.REVOKED;
            }
            case REVOKED -> {
                return next == RollingProvisionSummaryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingProvisionSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling provision summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling provision summary", code);
    }

    public double effectiveLoad() {
        return Math.round((double) tenorDays * (double) sequence * 100.0) / 100.0;
    }

    public RollingProvisionSummary copy() {
        return new RollingProvisionSummary(
                code,
                name,
                approved,
                contactEmail,
                entityCode,
                sequence,
                reviewer,
                segment,
                revision,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
