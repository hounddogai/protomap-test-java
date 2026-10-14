package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.text.Text;

/** One provision window, with what the planners need to act on it. */
public final class ProvisionWindow {
    private String code;
    private final String title;
    private final String summary;
    private final double fxRate;
    private String currency;
    private final double margin;
    private final int retries;
    private final String checksum;
    private int expiresAt;
    private ProvisionWindowStatus status;

    public ProvisionWindow(
            String code,
            String title,
            String summary,
            double fxRate,
            String currency,
            double margin,
            int retries,
            String checksum,
            int expiresAt,
            ProvisionWindowStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.fxRate = fxRate;
        this.currency = currency;
        this.margin = margin;
        this.retries = retries;
        this.checksum = checksum;
        this.expiresAt = expiresAt;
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

    public String getSummary() {
        return summary;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getMargin() {
        return margin;
    }

    public int getRetries() {
        return retries;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ProvisionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionWindowStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ProvisionWindowStatus.GRANTED || next == ProvisionWindowStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ProvisionWindowStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round(((double) expiresAt - fxRate) * 100.0) / 100.0;
    }

    public ProvisionWindow copy() {
        return new ProvisionWindow(
                code,
                title,
                summary,
                fxRate,
                currency,
                margin,
                retries,
                checksum,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
