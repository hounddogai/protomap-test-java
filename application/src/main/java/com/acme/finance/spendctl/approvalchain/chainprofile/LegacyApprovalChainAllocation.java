package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;

/** The record of a legacy approval chain allocation and its current status. */
public final class LegacyApprovalChainAllocation {
    private final String code;
    private final String name;
    private final int sequence;
    private int version;
    private final String contactEmail;
    private final boolean pinned;
    private final String externalRef;
    private final String summary;
    private LegacyApprovalChainAllocationStatus status;

    public LegacyApprovalChainAllocation(
            String code,
            String name,
            int sequence,
            int version,
            String contactEmail,
            boolean pinned,
            String externalRef,
            String summary,
            LegacyApprovalChainAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.version = version;
        this.contactEmail = contactEmail;
        this.pinned = pinned;
        this.externalRef = externalRef;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSummary() {
        return summary;
    }

    public LegacyApprovalChainAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyApprovalChainAllocationStatus status) {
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

    public boolean canMoveTo(LegacyApprovalChainAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LegacyApprovalChainAllocationStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == LegacyApprovalChainAllocationStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == LegacyApprovalChainAllocationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LegacyApprovalChainAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy approval chain allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "legacy approval chain allocation", code);
    }

    public double weightedTotal() {
        return Math.round((double) sequence * (double) version * 100.0) / 100.0;
    }

    public LegacyApprovalChainAllocation copy() {
        return new LegacyApprovalChainAllocation(
                code,
                name,
                sequence,
                version,
                contactEmail,
                pinned,
                externalRef,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
