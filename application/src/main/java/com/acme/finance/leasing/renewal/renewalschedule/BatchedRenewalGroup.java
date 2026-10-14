package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;

/** One batched renewal group, with what the planners need to act on it. */
public final class BatchedRenewalGroup {
    private final String code;
    private String name;
    private final double ratio;
    private String source;
    private String costCenter;
    private final double approvalLimit;
    private BatchedRenewalGroupStatus status;

    public BatchedRenewalGroup(
            String code,
            String name,
            double ratio,
            String source,
            String costCenter,
            double approvalLimit,
            BatchedRenewalGroupStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.source = source;
        this.costCenter = costCenter;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatio() {
        return ratio;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public BatchedRenewalGroupStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRenewalGroupStatus status) {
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

    public boolean canMoveTo(BatchedRenewalGroupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == BatchedRenewalGroupStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == BatchedRenewalGroupStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedRenewalGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched renewal group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round((approvalLimit + ratio) * 100.0) / 100.0;
    }

    public BatchedRenewalGroup copy() {
        return new BatchedRenewalGroup(code, name, ratio, source, costCenter, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
