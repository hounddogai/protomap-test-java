package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.text.Text;

/** One lenient receipt variance, with what the planners need to act on it. */
public final class LenientReceiptVariance {
    private final String code;
    private String name;
    private double margin;
    private final String segment;
    private final boolean pinned;
    private LenientReceiptVarianceStatus status;

    public LenientReceiptVariance(
            String code,
            String name,
            double margin,
            String segment,
            boolean pinned,
            LenientReceiptVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.segment = segment;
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

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isPinned() {
        return pinned;
    }

    public LenientReceiptVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LenientReceiptVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientReceiptVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == LenientReceiptVarianceStatus.REOPENED || next == LenientReceiptVarianceStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LenientReceiptVarianceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientReceiptVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient receipt variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return margin;
    }

    public LenientReceiptVariance copy() {
        return new LenientReceiptVariance(code, name, margin, segment, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
