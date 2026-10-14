package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.text.Text;

/** A strict approval chain quota as the approval chain team keeps it. */
public final class StrictApprovalChainQuota {
    private final String code;
    private final String title;
    private final int capacity;
    private final boolean pinned;
    private int version;
    private final int valueDate;
    private final String ownerId;
    private final int revision;
    private final String phone;
    private final String timezone;
    private StrictApprovalChainQuotaStatus status;

    public StrictApprovalChainQuota(
            String code,
            String title,
            int capacity,
            boolean pinned,
            int version,
            int valueDate,
            String ownerId,
            int revision,
            String phone,
            String timezone,
            StrictApprovalChainQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.pinned = pinned;
        this.version = version;
        this.valueDate = valueDate;
        this.ownerId = ownerId;
        this.revision = revision;
        this.phone = phone;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getRevision() {
        return revision;
    }

    public String getPhone() {
        return phone;
    }

    public String getTimezone() {
        return timezone;
    }

    public StrictApprovalChainQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(StrictApprovalChainQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictApprovalChainQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == StrictApprovalChainQuotaStatus.COMPLETED || next == StrictApprovalChainQuotaStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictApprovalChainQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict approval chain quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "strict approval chain quota", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) version + (double) valueDate) * 100.0) / 100.0;
    }

    public StrictApprovalChainQuota copy() {
        return new StrictApprovalChainQuota(
                code,
                title,
                capacity,
                pinned,
                version,
                valueDate,
                ownerId,
                revision,
                phone,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
