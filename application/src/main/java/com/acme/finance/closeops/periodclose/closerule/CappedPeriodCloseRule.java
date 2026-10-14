package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.text.Text;

/** The record of a capped period close rule and its current status. */
public final class CappedPeriodCloseRule {
    private String code;
    private final String label;
    private String ownerId;
    private int version;
    private final String notes;
    private final String costCenter;
    private final int sequence;
    private double principal;
    private final String glAccount;
    private final String fiscalPeriod;
    private final String reviewer;
    private CappedPeriodCloseRuleStatus status;

    public CappedPeriodCloseRule(
            String code,
            String label,
            String ownerId,
            int version,
            String notes,
            String costCenter,
            int sequence,
            double principal,
            String glAccount,
            String fiscalPeriod,
            String reviewer,
            CappedPeriodCloseRuleStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.version = version;
        this.notes = notes;
        this.costCenter = costCenter;
        this.sequence = sequence;
        this.principal = principal;
        this.glAccount = glAccount;
        this.fiscalPeriod = fiscalPeriod;
        this.reviewer = reviewer;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getNotes() {
        return notes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getSequence() {
        return sequence;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getReviewer() {
        return reviewer;
    }

    public CappedPeriodCloseRuleStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPeriodCloseRuleStatus status) {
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

    public boolean canMoveTo(CappedPeriodCloseRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedPeriodCloseRuleStatus.REJECTED;
            }
            case APPROVED -> {
                return next == CappedPeriodCloseRuleStatus.REJECTED || next == CappedPeriodCloseRuleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == CappedPeriodCloseRuleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedPeriodCloseRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped period close rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) sequence * (double) version * 100.0) / 100.0;
    }

    public CappedPeriodCloseRule copy() {
        return new CappedPeriodCloseRule(
                code,
                label,
                ownerId,
                version,
                notes,
                costCenter,
                sequence,
                principal,
                glAccount,
                fiscalPeriod,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
