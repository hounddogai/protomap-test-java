package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.text.Text;

/** A credit line exception. Its code is unique within a tenant. */
public final class CreditLineException {
    private String code;
    private String title;
    private final double margin;
    private int createdAt;
    private final boolean pinned;
    private final double rate;
    private int tenorDays;
    private final int expiresAt;
    private final boolean active;
    private final double maximum;
    private final String checksum;
    private CreditLineExceptionStatus status;

    public CreditLineException(
            String code,
            String title,
            double margin,
            int createdAt,
            boolean pinned,
            double rate,
            int tenorDays,
            int expiresAt,
            boolean active,
            double maximum,
            String checksum,
            CreditLineExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.createdAt = createdAt;
        this.pinned = pinned;
        this.rate = rate;
        this.tenorDays = tenorDays;
        this.expiresAt = expiresAt;
        this.active = active;
        this.maximum = maximum;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMargin() {
        return margin;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getRate() {
        return rate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public boolean isActive() {
        return active;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChecksum() {
        return checksum;
    }

    public CreditLineExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineExceptionStatus status) {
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

    public boolean canMoveTo(CreditLineExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CreditLineExceptionStatus.DRAINING;
            }
            case READY -> {
                return next == CreditLineExceptionStatus.DRAINING || next == CreditLineExceptionStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CreditLineExceptionStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((double) tenorDays * rate * 100.0) / 100.0;
    }

    public CreditLineException copy() {
        return new CreditLineException(
                code,
                title,
                margin,
                createdAt,
                pinned,
                rate,
                tenorDays,
                expiresAt,
                active,
                maximum,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
