package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.text.Text;

/** A filing metric as the filing team keeps it. */
public final class FilingMetric {
    private final String code;
    private final String title;
    private final String fiscalPeriod;
    private final String country;
    private int revision;
    private final String checksum;
    private double weight;
    private final String glAccount;
    private FilingMetricStatus status;

    public FilingMetric(
            String code,
            String title,
            String fiscalPeriod,
            String country,
            int revision,
            String checksum,
            double weight,
            String glAccount,
            FilingMetricStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.country = country;
        this.revision = revision;
        this.checksum = checksum;
        this.weight = weight;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCountry() {
        return country;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public FilingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(FilingMetricStatus status) {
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

    public boolean canMoveTo(FilingMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FilingMetricStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FilingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) revision + weight) * 100.0) / 100.0;
    }

    public FilingMetric copy() {
        return new FilingMetric(code, title, fiscalPeriod, country, revision, checksum, weight, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
