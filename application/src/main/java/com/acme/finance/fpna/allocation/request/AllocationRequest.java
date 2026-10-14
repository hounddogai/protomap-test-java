package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A allocation request. Its code is unique within a tenant. */
public final class AllocationRequest {
    private final String code;
    private final String title;
    private final String invoiceRef;
    private int createdAt;
    private final double taxRate;
    private final double floorValue;
    private final double score;
    private final Map<String, String> attributes;
    private final int sequence;
    private AllocationRequestStatus status;

    public AllocationRequest(
            String code,
            String title,
            String invoiceRef,
            int createdAt,
            double taxRate,
            double floorValue,
            double score,
            Map<String, String> attributes,
            int sequence,
            AllocationRequestStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.createdAt = createdAt;
        this.taxRate = taxRate;
        this.floorValue = floorValue;
        this.score = score;
        this.attributes = attributes;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getScore() {
        return score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getSequence() {
        return sequence;
    }

    public AllocationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationRequestStatus status) {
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

    public boolean canMoveTo(AllocationRequestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AllocationRequestStatus.DONE || next == AllocationRequestStatus.FAILED;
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
                return next == AllocationRequestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AllocationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double projectedLoad() {
        return Math.round((taxRate - (double) sequence) * 100.0) / 100.0;
    }

    public AllocationRequest copy() {
        return new AllocationRequest(
                code,
                title,
                invoiceRef,
                createdAt,
                taxRate,
                floorValue,
                score,
                attributes,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
