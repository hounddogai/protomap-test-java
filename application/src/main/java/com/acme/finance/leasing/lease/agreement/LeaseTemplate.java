package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;

/** A lease template. Its code is unique within a tenant. */
public final class LeaseTemplate {
    private final String code;
    private final String name;
    private final boolean pinned;
    private double approvalLimit;
    private final String glAccount;
    private String source;
    private double fxRate;
    private final double exposure;
    private int version;
    private final double floorValue;
    private final int windowDays;
    private LeaseTemplateStatus status;

    public LeaseTemplate(
            String code,
            String name,
            boolean pinned,
            double approvalLimit,
            String glAccount,
            String source,
            double fxRate,
            double exposure,
            int version,
            double floorValue,
            int windowDays,
            LeaseTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.approvalLimit = approvalLimit;
        this.glAccount = glAccount;
        this.source = source;
        this.fxRate = fxRate;
        this.exposure = exposure;
        this.version = version;
        this.floorValue = floorValue;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getExposure() {
        return exposure;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public LeaseTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LeaseTemplateStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LeaseTemplateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LeaseTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "lease template", code);
    }

    public double projectedLoad() {
        return Math.round((approvalLimit - (double) version) * 100.0) / 100.0;
    }

    public LeaseTemplate copy() {
        return new LeaseTemplate(
                code,
                name,
                pinned,
                approvalLimit,
                glAccount,
                source,
                fxRate,
                exposure,
                version,
                floorValue,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
