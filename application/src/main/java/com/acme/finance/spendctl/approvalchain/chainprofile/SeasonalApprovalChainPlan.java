package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;

/** A seasonal approval chain plan. Its code is unique within a tenant. */
public final class SeasonalApprovalChainPlan {
    private final String code;
    private String name;
    private final int priority;
    private double principal;
    private int expiresAt;
    private final String checksum;
    private final double score;
    private String fiscalPeriod;
    private final double margin;
    private final String glAccount;
    private final boolean visible;
    private SeasonalApprovalChainPlanStatus status;

    public SeasonalApprovalChainPlan(
            String code,
            String name,
            int priority,
            double principal,
            int expiresAt,
            String checksum,
            double score,
            String fiscalPeriod,
            double margin,
            String glAccount,
            boolean visible,
            SeasonalApprovalChainPlanStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.principal = principal;
        this.expiresAt = expiresAt;
        this.checksum = checksum;
        this.score = score;
        this.fiscalPeriod = fiscalPeriod;
        this.margin = margin;
        this.glAccount = glAccount;
        this.visible = visible;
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

    public int getPriority() {
        return priority;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getScore() {
        return score;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getMargin() {
        return margin;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isVisible() {
        return visible;
    }

    public SeasonalApprovalChainPlanStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalApprovalChainPlanStatus status) {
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

    public boolean canMoveTo(SeasonalApprovalChainPlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalApprovalChainPlanStatus.REJECTED;
            }
            case APPROVED -> {
                return next == SeasonalApprovalChainPlanStatus.REJECTED || next == SeasonalApprovalChainPlanStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalApprovalChainPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal approval chain plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal approval chain plan", code);
    }

    public double effectiveTotal() {
        return Math.round(principal * (double) expiresAt * 100.0) / 100.0;
    }

    public SeasonalApprovalChainPlan copy() {
        return new SeasonalApprovalChainPlan(
                code,
                name,
                priority,
                principal,
                expiresAt,
                checksum,
                score,
                fiscalPeriod,
                margin,
                glAccount,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
