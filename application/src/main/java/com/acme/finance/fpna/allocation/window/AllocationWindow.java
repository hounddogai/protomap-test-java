package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;

/** The record of a allocation window and its current status. */
public final class AllocationWindow {
    private String code;
    private String title;
    private int updatedAt;
    private final String name;
    private final String ownerId;
    private double principal;
    private final String invoiceRef;
    private AllocationWindowStatus status;

    public AllocationWindow(
            String code,
            String title,
            int updatedAt,
            String name,
            String ownerId,
            double principal,
            String invoiceRef,
            AllocationWindowStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.name = name;
        this.ownerId = ownerId;
        this.principal = principal;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public AllocationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AllocationWindowStatus.COMPLETED || next == AllocationWindowStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) updatedAt + principal) * 100.0) / 100.0;
    }

    public AllocationWindow copy() {
        return new AllocationWindow(code, title, updatedAt, name, ownerId, principal, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
