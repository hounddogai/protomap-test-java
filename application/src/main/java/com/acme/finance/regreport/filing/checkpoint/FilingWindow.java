package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;

/** A filing window. Its code is unique within a tenant. */
public final class FilingWindow {
    private final String code;
    private String name;
    private String reviewer;
    private double principal;
    private int version;
    private String entityCode;
    private double fxRate;
    private final String counterparty;
    private final int quantity;
    private FilingWindowStatus status;

    public FilingWindow(
            String code,
            String name,
            String reviewer,
            double principal,
            int version,
            String entityCode,
            double fxRate,
            String counterparty,
            int quantity,
            FilingWindowStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.principal = principal;
        this.version = version;
        this.entityCode = entityCode;
        this.fxRate = fxRate;
        this.counterparty = counterparty;
        this.quantity = quantity;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getQuantity() {
        return quantity;
    }

    public FilingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(FilingWindowStatus status) {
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

    public boolean canMoveTo(FilingWindowStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FilingWindowStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == FilingWindowStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "filing window", code);
    }

    public double netTotal() {
        return Math.round(fxRate * principal * 100.0) / 100.0;
    }

    public FilingWindow copy() {
        return new FilingWindow(
                code,
                name,
                reviewer,
                principal,
                version,
                entityCode,
                fxRate,
                counterparty,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
