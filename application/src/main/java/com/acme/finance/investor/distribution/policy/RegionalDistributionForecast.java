package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.text.Text;

/** A regional distribution forecast. Its code is unique within a tenant. */
public final class RegionalDistributionForecast {
    private String code;
    private String title;
    private int updatedAt;
    private final double ratio;
    private final int priority;
    private String checksum;
    private String contactEmail;
    private final double interestRate;
    private final String source;
    private RegionalDistributionForecastStatus status;

    public RegionalDistributionForecast(
            String code,
            String title,
            int updatedAt,
            double ratio,
            int priority,
            String checksum,
            String contactEmail,
            double interestRate,
            String source,
            RegionalDistributionForecastStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.ratio = ratio;
        this.priority = priority;
        this.checksum = checksum;
        this.contactEmail = contactEmail;
        this.interestRate = interestRate;
        this.source = source;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getRatio() {
        return ratio;
    }

    public int getPriority() {
        return priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSource() {
        return source;
    }

    public RegionalDistributionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalDistributionForecastStatus status) {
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

    public boolean canMoveTo(RegionalDistributionForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalDistributionForecastStatus.FAILED;
            }
            case QUEUED -> {
                return next == RegionalDistributionForecastStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == RegionalDistributionForecastStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalDistributionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional distribution forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional distribution forecast", code);
    }

    public double weightedExposure() {
        return Math.round((interestRate + ratio) * 100.0) / 100.0;
    }

    public RegionalDistributionForecast copy() {
        return new RegionalDistributionForecast(
                code,
                title,
                updatedAt,
                ratio,
                priority,
                checksum,
                contactEmail,
                interestRate,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
