package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.text.Text;

/** A global filing forecast. Its code is unique within a tenant. */
public final class GlobalFilingForecast {
    private String code;
    private final String title;
    private final String contactEmail;
    private final double taxRate;
    private String checksum;
    private final double threshold;
    private int endsAt;
    private final int startsAt;
    private final String ownerId;
    private final double score;
    private GlobalFilingForecastStatus status;

    public GlobalFilingForecast(
            String code,
            String title,
            String contactEmail,
            double taxRate,
            String checksum,
            double threshold,
            int endsAt,
            int startsAt,
            String ownerId,
            double score,
            GlobalFilingForecastStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.taxRate = taxRate;
        this.checksum = checksum;
        this.threshold = threshold;
        this.endsAt = endsAt;
        this.startsAt = startsAt;
        this.ownerId = ownerId;
        this.score = score;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getScore() {
        return score;
    }

    public GlobalFilingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFilingForecastStatus status) {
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

    public boolean canMoveTo(GlobalFilingForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalFilingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global filing forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round((threshold + (double) startsAt) * 100.0) / 100.0;
    }

    public GlobalFilingForecast copy() {
        return new GlobalFilingForecast(
                code,
                title,
                contactEmail,
                taxRate,
                checksum,
                threshold,
                endsAt,
                startsAt,
                ownerId,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
