package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;

/** One capped collateral rollup, with what the planners need to act on it. */
public final class CappedCollateralRollup {
    private final String code;
    private String label;
    private final boolean active;
    private final String costCenter;
    private final String ledgerCode;
    private final String name;
    private final String timezone;
    private int retries;
    private final boolean pinned;
    private final double approvalLimit;
    private CappedCollateralRollupStatus status;

    public CappedCollateralRollup(
            String code,
            String label,
            boolean active,
            String costCenter,
            String ledgerCode,
            String name,
            String timezone,
            int retries,
            boolean pinned,
            double approvalLimit,
            CappedCollateralRollupStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.costCenter = costCenter;
        this.ledgerCode = ledgerCode;
        this.name = name;
        this.timezone = timezone;
        this.retries = retries;
        this.pinned = pinned;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isActive() {
        return active;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public CappedCollateralRollupStatus getStatus() {
        return status;
    }

    public void setStatus(CappedCollateralRollupStatus status) {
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

    public boolean canMoveTo(CappedCollateralRollupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CappedCollateralRollupStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == CappedCollateralRollupStatus.SUSPENDED || next == CappedCollateralRollupStatus.CLOSED;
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

    public void moveTo(CappedCollateralRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped collateral rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round((double) retries * approvalLimit * 100.0) / 100.0;
    }

    public CappedCollateralRollup copy() {
        return new CappedCollateralRollup(
                code,
                label,
                active,
                costCenter,
                ledgerCode,
                name,
                timezone,
                retries,
                pinned,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
