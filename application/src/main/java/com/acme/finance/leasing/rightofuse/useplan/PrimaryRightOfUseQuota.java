package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;

/** The record of a primary right of use quota and its current status. */
public final class PrimaryRightOfUseQuota {
    private final String code;
    private String label;
    private final String name;
    private final double interestRate;
    private String summary;
    private final String entityCode;
    private final String counterparty;
    private double fxRate;
    private final String glAccount;
    private final boolean approved;
    private PrimaryRightOfUseQuotaStatus status;

    public PrimaryRightOfUseQuota(
            String code,
            String label,
            String name,
            double interestRate,
            String summary,
            String entityCode,
            String counterparty,
            double fxRate,
            String glAccount,
            boolean approved,
            PrimaryRightOfUseQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.interestRate = interestRate;
        this.summary = summary;
        this.entityCode = entityCode;
        this.counterparty = counterparty;
        this.fxRate = fxRate;
        this.glAccount = glAccount;
        this.approved = approved;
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

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isApproved() {
        return approved;
    }

    public PrimaryRightOfUseQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRightOfUseQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryRightOfUseQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryRightOfUseQuotaStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PrimaryRightOfUseQuotaStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryRightOfUseQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary right of use quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round((fxRate - interestRate) * 100.0) / 100.0;
    }

    public PrimaryRightOfUseQuota copy() {
        return new PrimaryRightOfUseQuota(
                code,
                label,
                name,
                interestRate,
                summary,
                entityCode,
                counterparty,
                fxRate,
                glAccount,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
