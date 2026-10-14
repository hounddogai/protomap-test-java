package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A collateral plan as the collateral team keeps it. */
public final class CollateralPlan {
    private final String code;
    private String title;
    private String channel;
    private int startsAt;
    private final int bookingDate;
    private final Map<String, String> attributes;
    private final String description;
    private final String source;
    private final double weight;
    private final String invoiceRef;
    private CollateralPlanStatus status;

    public CollateralPlan(
            String code,
            String title,
            String channel,
            int startsAt,
            int bookingDate,
            Map<String, String> attributes,
            String description,
            String source,
            double weight,
            String invoiceRef,
            CollateralPlanStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.startsAt = startsAt;
        this.bookingDate = bookingDate;
        this.attributes = attributes;
        this.description = description;
        this.source = source;
        this.weight = weight;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getDescription() {
        return description;
    }

    public String getSource() {
        return source;
    }

    public double getWeight() {
        return weight;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public CollateralPlanStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralPlanStatus status) {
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

    public boolean canMoveTo(CollateralPlanStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CollateralPlanStatus.READY || next == CollateralPlanStatus.STOPPED;
            }
            case WARMING -> {
                return next == CollateralPlanStatus.READY;
            }
            case READY -> {
                return next == CollateralPlanStatus.DRAINING || next == CollateralPlanStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CollateralPlanStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CollateralPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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

    public double effectiveExposure() {
        return Math.round((double) bookingDate * weight * 100.0) / 100.0;
    }

    public CollateralPlan copy() {
        return new CollateralPlan(
                code,
                title,
                channel,
                startsAt,
                bookingDate,
                attributes,
                description,
                source,
                weight,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
