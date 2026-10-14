package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.text.Text;

/** A filing preference as the filing team keeps it. */
public final class FilingPreference {
    private final String code;
    private String label;
    private int limit;
    private String country;
    private int revision;
    private final String counterparty;
    private final String segment;
    private final int version;
    private final String fiscalPeriod;
    private FilingPreferenceStatus status;

    public FilingPreference(
            String code,
            String label,
            int limit,
            String country,
            int revision,
            String counterparty,
            String segment,
            int version,
            String fiscalPeriod,
            FilingPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.country = country;
        this.revision = revision;
        this.counterparty = counterparty;
        this.segment = segment;
        this.version = version;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getSegment() {
        return segment;
    }

    public int getVersion() {
        return version;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public FilingPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(FilingPreferenceStatus status) {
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

    public boolean canMoveTo(FilingPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == FilingPreferenceStatus.REJECTED;
            }
            case REJECTED -> {
                return next == FilingPreferenceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round(((double) revision - (double) limit) * 100.0) / 100.0;
    }

    public FilingPreference copy() {
        return new FilingPreference(
                code,
                label,
                limit,
                country,
                revision,
                counterparty,
                segment,
                version,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
