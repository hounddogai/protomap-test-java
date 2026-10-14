package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.text.Text;

/** One variance target, with what the planners need to act on it. */
public final class VarianceTarget {
    private final String code;
    private final String title;
    private final String country;
    private final String segment;
    private final int tenorDays;
    private final int limit;
    private final String entityCode;
    private final String invoiceRef;
    private int startsAt;
    private final String channel;
    private VarianceTargetStatus status;

    public VarianceTarget(
            String code,
            String title,
            String country,
            String segment,
            int tenorDays,
            int limit,
            String entityCode,
            String invoiceRef,
            int startsAt,
            String channel,
            VarianceTargetStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.segment = segment;
        this.tenorDays = tenorDays;
        this.limit = limit;
        this.entityCode = entityCode;
        this.invoiceRef = invoiceRef;
        this.startsAt = startsAt;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public String getSegment() {
        return segment;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getLimit() {
        return limit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getChannel() {
        return channel;
    }

    public VarianceTargetStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceTargetStatus status) {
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

    public boolean canMoveTo(VarianceTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == VarianceTargetStatus.REJECTED;
            }
            case REJECTED -> {
                return next == VarianceTargetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VarianceTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((double) limit * (double) tenorDays * 100.0) / 100.0;
    }

    public VarianceTarget copy() {
        return new VarianceTarget(
                code,
                title,
                country,
                segment,
                tenorDays,
                limit,
                entityCode,
                invoiceRef,
                startsAt,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
