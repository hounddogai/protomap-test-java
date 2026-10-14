package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;

/** A lenient plan version adjustment. Its code is unique within a tenant. */
public final class LenientPlanVersionAdjustment {
    private String code;
    private final String name;
    private String title;
    private String costCenter;
    private final double discount;
    private final String contactEmail;
    private final double threshold;
    private final String invoiceRef;
    private final int quantity;
    private LenientPlanVersionAdjustmentStatus status;

    public LenientPlanVersionAdjustment(
            String code,
            String name,
            String title,
            String costCenter,
            double discount,
            String contactEmail,
            double threshold,
            String invoiceRef,
            int quantity,
            LenientPlanVersionAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.costCenter = costCenter;
        this.discount = discount;
        this.contactEmail = contactEmail;
        this.threshold = threshold;
        this.invoiceRef = invoiceRef;
        this.quantity = quantity;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getDiscount() {
        return discount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public LenientPlanVersionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPlanVersionAdjustmentStatus status) {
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

    public boolean canMoveTo(LenientPlanVersionAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientPlanVersionAdjustmentStatus.QUEUED || next == LenientPlanVersionAdjustmentStatus.DONE;
            }
            case QUEUED -> {
                return next == LenientPlanVersionAdjustmentStatus.DONE || next == LenientPlanVersionAdjustmentStatus.FAILED;
            }
            case RUNNING -> {
                return next == LenientPlanVersionAdjustmentStatus.DONE || next == LenientPlanVersionAdjustmentStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientPlanVersionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient plan version adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(threshold * (double) quantity * 100.0) / 100.0;
    }

    public LenientPlanVersionAdjustment copy() {
        return new LenientPlanVersionAdjustment(
                code,
                name,
                title,
                costCenter,
                discount,
                contactEmail,
                threshold,
                invoiceRef,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
