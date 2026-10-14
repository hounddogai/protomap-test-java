package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;

/** A capital call manifest. Its code is unique within a tenant. */
public final class CapitalCallManifest {
    private String code;
    private String name;
    private String description;
    private final double margin;
    private double ceiling;
    private CapitalCallManifestStatus status;

    public CapitalCallManifest(
            String code,
            String name,
            String description,
            double margin,
            double ceiling,
            CapitalCallManifestStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.margin = margin;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getMargin() {
        return margin;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public CapitalCallManifestStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallManifestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CapitalCallManifestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == CapitalCallManifestStatus.REOPENED;
            }
            case REOPENED -> {
                return next == CapitalCallManifestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round(margin * ceiling * 100.0) / 100.0;
    }

    public CapitalCallManifest copy() {
        return new CapitalCallManifest(code, name, description, margin, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
