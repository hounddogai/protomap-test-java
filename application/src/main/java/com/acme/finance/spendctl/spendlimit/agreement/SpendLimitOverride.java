package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;

/** One spend limit override, with what the planners need to act on it. */
public final class SpendLimitOverride {
    private String code;
    private final String title;
    private final double margin;
    private double floorValue;
    private String checksum;
    private String invoiceRef;
    private int quantity;
    private final double principal;
    private final String segment;
    private SpendLimitOverrideStatus status;

    public SpendLimitOverride(
            String code,
            String title,
            double margin,
            double floorValue,
            String checksum,
            String invoiceRef,
            int quantity,
            double principal,
            String segment,
            SpendLimitOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.floorValue = floorValue;
        this.checksum = checksum;
        this.invoiceRef = invoiceRef;
        this.quantity = quantity;
        this.principal = principal;
        this.segment = segment;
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

    public double getMargin() {
        return margin;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSegment() {
        return segment;
    }

    public SpendLimitOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitOverrideStatus status) {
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

    public boolean canMoveTo(SpendLimitOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SpendLimitOverrideStatus.READY || next == SpendLimitOverrideStatus.STOPPED;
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "spend limit override", code);
    }

    public double projectedVolume() {
        return Math.round((principal + floorValue) * 100.0) / 100.0;
    }

    public SpendLimitOverride copy() {
        return new SpendLimitOverride(
                code,
                title,
                margin,
                floorValue,
                checksum,
                invoiceRef,
                quantity,
                principal,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
