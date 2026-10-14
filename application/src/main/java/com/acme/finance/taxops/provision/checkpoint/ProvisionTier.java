package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.text.Text;

/** A provision tier. Its code is unique within a tenant. */
public final class ProvisionTier {
    private final String code;
    private String title;
    private String summary;
    private final String segment;
    private final double approvalLimit;
    private ProvisionTierStatus status;

    public ProvisionTier(
            String code,
            String title,
            String summary,
            String segment,
            double approvalLimit,
            ProvisionTierStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.segment = segment;
        this.approvalLimit = approvalLimit;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSegment() {
        return segment;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ProvisionTierStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionTierStatus status) {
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

    public boolean canMoveTo(ProvisionTierStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ProvisionTierStatus.PUBLISHED || next == ProvisionTierStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ProvisionTierStatus.PUBLISHED || next == ProvisionTierStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public ProvisionTier copy() {
        return new ProvisionTier(code, title, summary, segment, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
