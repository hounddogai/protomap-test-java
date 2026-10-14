package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.text.Text;

/** One primary standalone price request, with what the planners need to act on it. */
public final class PrimaryStandalonePriceRequest {
    private String code;
    private String title;
    private int graceDays;
    private final double margin;
    private String region;
    private PrimaryStandalonePriceRequestStatus status;

    public PrimaryStandalonePriceRequest(
            String code,
            String title,
            int graceDays,
            double margin,
            String region,
            PrimaryStandalonePriceRequestStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.margin = margin;
        this.region = region;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getMargin() {
        return margin;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public PrimaryStandalonePriceRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryStandalonePriceRequestStatus status) {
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

    public boolean canMoveTo(PrimaryStandalonePriceRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PrimaryStandalonePriceRequestStatus.SCHEDULED;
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
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PrimaryStandalonePriceRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary standalone price request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) graceDays * margin * 100.0) / 100.0;
    }

    public PrimaryStandalonePriceRequest copy() {
        return new PrimaryStandalonePriceRequest(code, title, graceDays, margin, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
