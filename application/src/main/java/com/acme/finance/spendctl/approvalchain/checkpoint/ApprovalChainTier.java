package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One approval chain tier, with what the planners need to act on it. */
public final class ApprovalChainTier {
    private String code;
    private final String title;
    private final boolean pinned;
    private final Map<String, String> attributes;
    private int endsAt;
    private final int retries;
    private String invoiceRef;
    private String unit;
    private ApprovalChainTierStatus status;

    public ApprovalChainTier(
            String code,
            String title,
            boolean pinned,
            Map<String, String> attributes,
            int endsAt,
            int retries,
            String invoiceRef,
            String unit,
            ApprovalChainTierStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.attributes = attributes;
        this.endsAt = endsAt;
        this.retries = retries;
        this.invoiceRef = invoiceRef;
        this.unit = unit;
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

    public boolean isPinned() {
        return pinned;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getRetries() {
        return retries;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public ApprovalChainTierStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainTierStatus status) {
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

    public boolean canMoveTo(ApprovalChainTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == ApprovalChainTierStatus.QUEUED || next == ApprovalChainTierStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ApprovalChainTierStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveLoad() {
        return Math.round(((double) retries + (double) endsAt) * 100.0) / 100.0;
    }

    public ApprovalChainTier copy() {
        return new ApprovalChainTier(code, title, pinned, attributes, endsAt, retries, invoiceRef, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
