package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.text.Text;

/** One filing variance, with what the planners need to act on it. */
public final class FilingVariance {
    private final String code;
    private final String title;
    private final String counterparty;
    private int createdAt;
    private final String locale;
    private final String checksum;
    private final double fxRate;
    private final int windowDays;
    private FilingVarianceStatus status;

    public FilingVariance(
            String code,
            String title,
            String counterparty,
            int createdAt,
            String locale,
            String checksum,
            double fxRate,
            int windowDays,
            FilingVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.createdAt = createdAt;
        this.locale = locale;
        this.checksum = checksum;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public FilingVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(FilingVarianceStatus status) {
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

    public boolean canMoveTo(FilingVarianceStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingVarianceStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FilingVarianceStatus.DONE;
            }
            case DONE -> {
                return next == FilingVarianceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FilingVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round((fxRate - (double) windowDays) * 100.0) / 100.0;
    }

    public FilingVariance copy() {
        return new FilingVariance(code, title, counterparty, createdAt, locale, checksum, fxRate, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
