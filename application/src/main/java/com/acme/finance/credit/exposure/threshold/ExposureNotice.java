package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a exposure notice and its current status. */
public final class ExposureNotice {
    private final String code;
    private String title;
    private int expiresAt;
    private double margin;
    private double minimum;
    private final String currency;
    private ExposureNoticeStatus status;

    public ExposureNotice(
            String code,
            String title,
            int expiresAt,
            double margin,
            double minimum,
            String currency,
            ExposureNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.margin = margin;
        this.minimum = minimum;
        this.currency = currency;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getCurrency() {
        return currency;
    }

    public ExposureNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ExposureNoticeStatus.DONE;
            }
            case RUNNING -> {
                return next == ExposureNoticeStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "exposure notice", code);
    }

    public double netTotal() {
        return Math.round(((double) expiresAt + minimum) * 100.0) / 100.0;
    }

    public ExposureNotice copy() {
        return new ExposureNotice(code, title, expiresAt, margin, minimum, currency, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
