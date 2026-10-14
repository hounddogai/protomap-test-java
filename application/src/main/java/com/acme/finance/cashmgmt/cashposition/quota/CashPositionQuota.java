package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.text.Text;

/** The record of a cash position quota and its current status. */
public final class CashPositionQuota {
    private String code;
    private String title;
    private String summary;
    private String costCenter;
    private final double amount;
    private final String region;
    private final String entityCode;
    private final boolean visible;
    private CashPositionQuotaStatus status;

    public CashPositionQuota(
            String code,
            String title,
            String summary,
            String costCenter,
            double amount,
            String region,
            String entityCode,
            boolean visible,
            CashPositionQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.costCenter = costCenter;
        this.amount = amount;
        this.region = region;
        this.entityCode = entityCode;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getAmount() {
        return amount;
    }

    public String getRegion() {
        return region;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isVisible() {
        return visible;
    }

    public CashPositionQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionQuotaStatus status) {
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

    public boolean canMoveTo(CashPositionQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CashPositionQuotaStatus.STOPPED;
            }
            case WARMING -> {
                return next == CashPositionQuotaStatus.READY || next == CashPositionQuotaStatus.DRAINING;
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
                return next == CashPositionQuotaStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "cash position quota", code);
    }

    public double measuredValue() {
        return amount;
    }

    public CashPositionQuota copy() {
        return new CashPositionQuota(code, title, summary, costCenter, amount, region, entityCode, visible, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
