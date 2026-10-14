package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;

/** A approval chain override. Its code is unique within a tenant. */
public final class ApprovalChainOverride {
    private String code;
    private String name;
    private final double principal;
    private final boolean archived;
    private final String phone;
    private int revision;
    private int version;
    private ApprovalChainOverrideStatus status;

    public ApprovalChainOverride(
            String code,
            String name,
            double principal,
            boolean archived,
            String phone,
            int revision,
            int version,
            ApprovalChainOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.archived = archived;
        this.phone = phone;
        this.revision = revision;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getPhone() {
        return phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public ApprovalChainOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == ApprovalChainOverrideStatus.RUNNING || next == ApprovalChainOverrideStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ApprovalChainOverrideStatus.DONE || next == ApprovalChainOverrideStatus.FAILED;
            }
            case DONE -> {
                return next == ApprovalChainOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "approval chain override", code);
    }

    public double effectiveValue() {
        return Math.round(((double) revision + principal) * 100.0) / 100.0;
    }

    public ApprovalChainOverride copy() {
        return new ApprovalChainOverride(code, name, principal, archived, phone, revision, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
