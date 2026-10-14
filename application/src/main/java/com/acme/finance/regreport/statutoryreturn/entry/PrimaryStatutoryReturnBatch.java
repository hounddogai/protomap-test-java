package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;

/** The record of a primary statutory return batch and its current status. */
public final class PrimaryStatutoryReturnBatch {
    private final String code;
    private String name;
    private double margin;
    private final String locale;
    private double maximum;
    private double ratio;
    private final int graceDays;
    private String checksum;
    private final double discount;
    private final String title;
    private int expiresAt;
    private PrimaryStatutoryReturnBatchStatus status;

    public PrimaryStatutoryReturnBatch(
            String code,
            String name,
            double margin,
            String locale,
            double maximum,
            double ratio,
            int graceDays,
            String checksum,
            double discount,
            String title,
            int expiresAt,
            PrimaryStatutoryReturnBatchStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.locale = locale;
        this.maximum = maximum;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.checksum = checksum;
        this.discount = discount;
        this.title = title;
        this.expiresAt = expiresAt;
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

    public String getLocale() {
        return locale;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public PrimaryStatutoryReturnBatchStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryStatutoryReturnBatchStatus status) {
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

    public boolean canMoveTo(PrimaryStatutoryReturnBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PrimaryStatutoryReturnBatchStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryStatutoryReturnBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary statutory return batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(discount * (double) expiresAt * 100.0) / 100.0;
    }

    public PrimaryStatutoryReturnBatch copy() {
        return new PrimaryStatutoryReturnBatch(
                code,
                name,
                margin,
                locale,
                maximum,
                ratio,
                graceDays,
                checksum,
                discount,
                title,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
