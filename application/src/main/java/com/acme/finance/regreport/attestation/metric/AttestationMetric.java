package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.text.Text;

/** A attestation metric as the attestation team keeps it. */
public final class AttestationMetric {
    private final String code;
    private String label;
    private String fiscalPeriod;
    private int version;
    private String country;
    private final double margin;
    private final String source;
    private final double maximum;
    private int revision;
    private AttestationMetricStatus status;

    public AttestationMetric(
            String code,
            String label,
            String fiscalPeriod,
            int version,
            String country,
            double margin,
            String source,
            double maximum,
            int revision,
            AttestationMetricStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.version = version;
        this.country = country;
        this.margin = margin;
        this.source = source;
        this.maximum = maximum;
        this.revision = revision;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public AttestationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) revision + margin) * 100.0) / 100.0;
    }

    public AttestationMetric copy() {
        return new AttestationMetric(
                code,
                label,
                fiscalPeriod,
                version,
                country,
                margin,
                source,
                maximum,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
