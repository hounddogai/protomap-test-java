package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.text.Text;

/** A receipt forecast. Its code is unique within a tenant. */
public final class ReceiptForecast {
    private final String code;
    private final String title;
    private final String notes;
    private final String country;
    private final double score;
    private final int tenorDays;
    private ReceiptForecastStatus status;

    public ReceiptForecast(
            String code,
            String title,
            String notes,
            String country,
            double score,
            int tenorDays,
            ReceiptForecastStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.country = country;
        this.score = score;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public String getCountry() {
        return country;
    }

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public ReceiptForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptForecastStatus status) {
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

    public boolean canMoveTo(ReceiptForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ReceiptForecastStatus.APPROVED || next == ReceiptForecastStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ReceiptForecastStatus.REJECTED || next == ReceiptForecastStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ReceiptForecastStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ReceiptForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round((double) tenorDays * score * 100.0) / 100.0;
    }

    public ReceiptForecast copy() {
        return new ReceiptForecast(code, title, notes, country, score, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
