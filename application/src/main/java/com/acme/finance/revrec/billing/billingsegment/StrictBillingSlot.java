package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.text.Text;

/** A strict billing slot as the billing team keeps it. */
public final class StrictBillingSlot {
    private String code;
    private final String title;
    private final int batchSize;
    private final int attempts;
    private int priority;
    private final boolean archived;
    private int revision;
    private String externalRef;
    private String phone;
    private final double discount;
    private StrictBillingSlotStatus status;

    public StrictBillingSlot(
            String code,
            String title,
            int batchSize,
            int attempts,
            int priority,
            boolean archived,
            int revision,
            String externalRef,
            String phone,
            double discount,
            StrictBillingSlotStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.attempts = attempts;
        this.priority = priority;
        this.archived = archived;
        this.revision = revision;
        this.externalRef = externalRef;
        this.phone = phone;
        this.discount = discount;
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

    public int getBatchSize() {
        return batchSize;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getDiscount() {
        return discount;
    }

    public StrictBillingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(StrictBillingSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictBillingSlotStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictBillingSlotStatus.VALIDATED || next == StrictBillingSlotStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == StrictBillingSlotStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == StrictBillingSlotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictBillingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict billing slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netVolume() {
        return Math.round((double) batchSize * discount * 100.0) / 100.0;
    }

    public StrictBillingSlot copy() {
        return new StrictBillingSlot(
                code,
                title,
                batchSize,
                attempts,
                priority,
                archived,
                revision,
                externalRef,
                phone,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
