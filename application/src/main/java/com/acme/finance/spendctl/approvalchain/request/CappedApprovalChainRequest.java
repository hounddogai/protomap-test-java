package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.text.Text;

/** One capped approval chain request, with what the planners need to act on it. */
public final class CappedApprovalChainRequest {
    private final String code;
    private final String label;
    private final int bookingDate;
    private final double cost;
    private final String phone;
    private final String fiscalPeriod;
    private final boolean archived;
    private final String costCenter;
    private final String category;
    private CappedApprovalChainRequestStatus status;

    public CappedApprovalChainRequest(
            String code,
            String label,
            int bookingDate,
            double cost,
            String phone,
            String fiscalPeriod,
            boolean archived,
            String costCenter,
            String category,
            CappedApprovalChainRequestStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.cost = cost;
        this.phone = phone;
        this.fiscalPeriod = fiscalPeriod;
        this.archived = archived;
        this.costCenter = costCenter;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCost() {
        return cost;
    }

    public String getPhone() {
        return phone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCategory() {
        return category;
    }

    public CappedApprovalChainRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CappedApprovalChainRequestStatus status) {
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

    public boolean canMoveTo(CappedApprovalChainRequestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CappedApprovalChainRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped approval chain request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round((double) bookingDate * cost * 100.0) / 100.0;
    }

    public CappedApprovalChainRequest copy() {
        return new CappedApprovalChainRequest(
                code,
                label,
                bookingDate,
                cost,
                phone,
                fiscalPeriod,
                archived,
                costCenter,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
