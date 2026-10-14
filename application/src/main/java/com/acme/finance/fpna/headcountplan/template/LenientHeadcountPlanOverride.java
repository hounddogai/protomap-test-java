package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.text.Text;

/** A lenient headcount plan override as the headcount plan team keeps it. */
public final class LenientHeadcountPlanOverride {
    private String code;
    private final String title;
    private String entityCode;
    private String costCenter;
    private final String category;
    private int retries;
    private final String summary;
    private final String invoiceRef;
    private LenientHeadcountPlanOverrideStatus status;

    public LenientHeadcountPlanOverride(
            String code,
            String title,
            String entityCode,
            String costCenter,
            String category,
            int retries,
            String summary,
            String invoiceRef,
            LenientHeadcountPlanOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.costCenter = costCenter;
        this.category = category;
        this.retries = retries;
        this.summary = summary;
        this.invoiceRef = invoiceRef;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getCategory() {
        return category;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getSummary() {
        return summary;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public LenientHeadcountPlanOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(LenientHeadcountPlanOverrideStatus status) {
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

    public boolean canMoveTo(LenientHeadcountPlanOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LenientHeadcountPlanOverrideStatus.REJECTED;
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

    public void moveTo(LenientHeadcountPlanOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient headcount plan override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public LenientHeadcountPlanOverride copy() {
        return new LenientHeadcountPlanOverride(
                code,
                title,
                entityCode,
                costCenter,
                category,
                retries,
                summary,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
