package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;

/** A allocation milestone as the allocation team keeps it. */
public final class AllocationMilestone {
    private String code;
    private final String title;
    private String timezone;
    private String region;
    private final String invoiceRef;
    private int quantity;
    private AllocationMilestoneStatus status;

    public AllocationMilestone(
            String code,
            String title,
            String timezone,
            String region,
            String invoiceRef,
            int quantity,
            AllocationMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.region = region;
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

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public AllocationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationMilestoneStatus status) {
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

    public boolean canMoveTo(AllocationMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AllocationMilestoneStatus.GRANTED || next == AllocationMilestoneStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public AllocationMilestone copy() {
        return new AllocationMilestone(code, title, timezone, region, invoiceRef, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
