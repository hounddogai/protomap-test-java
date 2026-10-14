package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.text.Text;

/** The record of a fallback allocation draft and its current status. */
public final class FallbackAllocationDraft {
    private final String code;
    private final String title;
    private final int batchSize;
    private final boolean visible;
    private final double ceiling;
    private FallbackAllocationDraftStatus status;

    public FallbackAllocationDraft(
            String code,
            String title,
            int batchSize,
            boolean visible,
            double ceiling,
            FallbackAllocationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.visible = visible;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCeiling() {
        return ceiling;
    }

    public FallbackAllocationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackAllocationDraftStatus status) {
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

    public boolean canMoveTo(FallbackAllocationDraftStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == FallbackAllocationDraftStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackAllocationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback allocation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback allocation draft", code);
    }

    public double projectedValue() {
        return Math.round(((double) batchSize + ceiling) * 100.0) / 100.0;
    }

    public FallbackAllocationDraft copy() {
        return new FallbackAllocationDraft(code, title, batchSize, visible, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
