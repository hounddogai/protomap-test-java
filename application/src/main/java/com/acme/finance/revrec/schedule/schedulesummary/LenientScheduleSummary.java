package com.acme.finance.revrec.schedule.schedulesummary;

import com.acme.finance.kit.text.Text;

/** A lenient schedule summary as the schedule team keeps it. */
public final class LenientScheduleSummary {
    private final String code;
    private String name;
    private final double principal;
    private final double ceiling;
    private final double discount;
    private String contactEmail;
    private final int valueDate;
    private LenientScheduleSummaryStatus status;

    public LenientScheduleSummary(
            String code,
            String name,
            double principal,
            double ceiling,
            double discount,
            String contactEmail,
            int valueDate,
            LenientScheduleSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.ceiling = ceiling;
        this.discount = discount;
        this.contactEmail = contactEmail;
        this.valueDate = valueDate;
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

    public double getPrincipal() {
        return principal;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getDiscount() {
        return discount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LenientScheduleSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(LenientScheduleSummaryStatus status) {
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

    public boolean canMoveTo(LenientScheduleSummaryStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LenientScheduleSummaryStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == LenientScheduleSummaryStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == LenientScheduleSummaryStatus.COMPLETED || next == LenientScheduleSummaryStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LenientScheduleSummaryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LenientScheduleSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient schedule summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedValue() {
        return Math.round((double) valueDate * principal * 100.0) / 100.0;
    }

    public LenientScheduleSummary copy() {
        return new LenientScheduleSummary(code, name, principal, ceiling, discount, contactEmail, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
