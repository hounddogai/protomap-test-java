package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;

/** A schedule summary. Its code is unique within a tenant. */
public final class ScheduleSummary {
    private final String code;
    private String name;
    private int valueDate;
    private final String timezone;
    private final String region;
    private final String invoiceRef;
    private final int priority;
    private int endsAt;
    private final String label;
    private final String phone;
    private final boolean pinned;
    private ScheduleSummaryStatus status;

    public ScheduleSummary(
            String code,
            String name,
            int valueDate,
            String timezone,
            String region,
            String invoiceRef,
            int priority,
            int endsAt,
            String label,
            String phone,
            boolean pinned,
            ScheduleSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.timezone = timezone;
        this.region = region;
        this.invoiceRef = invoiceRef;
        this.priority = priority;
        this.endsAt = endsAt;
        this.label = label;
        this.phone = phone;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getRegion() {
        return region;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getPriority() {
        return priority;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ScheduleSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleSummaryStatus status) {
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

    public boolean canMoveTo(ScheduleSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduleSummaryStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduleSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) priority - (double) endsAt) * 100.0) / 100.0;
    }

    public ScheduleSummary copy() {
        return new ScheduleSummary(
                code,
                name,
                valueDate,
                timezone,
                region,
                invoiceRef,
                priority,
                endsAt,
                label,
                phone,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
