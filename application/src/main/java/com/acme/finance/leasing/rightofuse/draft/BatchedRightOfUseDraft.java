package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;

/** A batched right of use draft as the right of use team keeps it. */
public final class BatchedRightOfUseDraft {
    private final String code;
    private String title;
    private final int valueDate;
    private final String unit;
    private String locale;
    private BatchedRightOfUseDraftStatus status;

    public BatchedRightOfUseDraft(
            String code,
            String title,
            int valueDate,
            String unit,
            String locale,
            BatchedRightOfUseDraftStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.unit = unit;
        this.locale = locale;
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

    public int getValueDate() {
        return valueDate;
    }

    public String getUnit() {
        return unit;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public BatchedRightOfUseDraftStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRightOfUseDraftStatus status) {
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

    public boolean canMoveTo(BatchedRightOfUseDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedRightOfUseDraftStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == BatchedRightOfUseDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedRightOfUseDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched right of use draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched right of use draft", code);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public BatchedRightOfUseDraft copy() {
        return new BatchedRightOfUseDraft(code, title, valueDate, unit, locale, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
