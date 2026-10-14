package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;

/** A lenient renewal notice as the renewal team keeps it. */
public final class LenientRenewalNotice {
    private final String code;
    private final String title;
    private final String segment;
    private final double maximum;
    private final String source;
    private final double floorValue;
    private LenientRenewalNoticeStatus status;

    public LenientRenewalNotice(
            String code,
            String title,
            String segment,
            double maximum,
            String source,
            double floorValue,
            LenientRenewalNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.maximum = maximum;
        this.source = source;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getSource() {
        return source;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public LenientRenewalNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRenewalNoticeStatus status) {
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

    public boolean canMoveTo(LenientRenewalNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientRenewalNoticeStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LenientRenewalNoticeStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientRenewalNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient renewal notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round((floorValue - maximum) * 100.0) / 100.0;
    }

    public LenientRenewalNotice copy() {
        return new LenientRenewalNotice(code, title, segment, maximum, source, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
