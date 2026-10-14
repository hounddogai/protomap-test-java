package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;

/** A manual collateral segment as the collateral team keeps it. */
public final class ManualCollateralSegment {
    private String code;
    private String title;
    private int limit;
    private final int graceDays;
    private String invoiceRef;
    private final int capacity;
    private final String costCenter;
    private ManualCollateralSegmentStatus status;

    public ManualCollateralSegment(
            String code,
            String title,
            int limit,
            int graceDays,
            String invoiceRef,
            int capacity,
            String costCenter,
            ManualCollateralSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
        this.capacity = capacity;
        this.costCenter = costCenter;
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

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public ManualCollateralSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCollateralSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualCollateralSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualCollateralSegmentStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ManualCollateralSegmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualCollateralSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual collateral segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual collateral segment", code);
    }

    public double adjustedTotal() {
        return Math.round((double) capacity * (double) limit * 100.0) / 100.0;
    }

    public ManualCollateralSegment copy() {
        return new ManualCollateralSegment(code, title, limit, graceDays, invoiceRef, capacity, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
