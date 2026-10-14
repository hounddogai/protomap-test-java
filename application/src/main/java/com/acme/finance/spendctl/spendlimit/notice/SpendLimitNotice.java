package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.text.Text;

/** A spend limit notice as the spend limit team keeps it. */
public final class SpendLimitNotice {
    private String code;
    private String name;
    private double weight;
    private final boolean approved;
    private final String summary;
    private final double budget;
    private final String costCenter;
    private final String invoiceRef;
    private final String source;
    private SpendLimitNoticeStatus status;

    public SpendLimitNotice(
            String code,
            String name,
            double weight,
            boolean approved,
            String summary,
            double budget,
            String costCenter,
            String invoiceRef,
            String source,
            SpendLimitNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.approved = approved;
        this.summary = summary;
        this.budget = budget;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.source = source;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getSource() {
        return source;
    }

    public SpendLimitNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitNoticeStatus status) {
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

    public boolean canMoveTo(SpendLimitNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SpendLimitNoticeStatus.ACTIVE || next == SpendLimitNoticeStatus.CLOSED;
            }
            case PENDING -> {
                return next == SpendLimitNoticeStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SpendLimitNoticeStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(budget * weight * 100.0) / 100.0;
    }

    public SpendLimitNotice copy() {
        return new SpendLimitNotice(
                code,
                name,
                weight,
                approved,
                summary,
                budget,
                costCenter,
                invoiceRef,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
