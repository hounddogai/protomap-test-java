package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.text.Text;

/** A pool group. Its code is unique within a tenant. */
public final class PoolGroup {
    private String code;
    private String title;
    private String currency;
    private final double exposure;
    private String category;
    private final String source;
    private final double weight;
    private int version;
    private final String notes;
    private PoolGroupStatus status;

    public PoolGroup(
            String code,
            String title,
            String currency,
            double exposure,
            String category,
            String source,
            double weight,
            int version,
            String notes,
            PoolGroupStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.exposure = exposure;
        this.category = category;
        this.source = source;
        this.weight = weight;
        this.version = version;
        this.notes = notes;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSource() {
        return source;
    }

    public double getWeight() {
        return weight;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getNotes() {
        return notes;
    }

    public PoolGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PoolGroupStatus status) {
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

    public boolean canMoveTo(PoolGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == PoolGroupStatus.QUEUED || next == PoolGroupStatus.RUNNING;
            }
            case QUEUED -> {
                return next == PoolGroupStatus.RUNNING;
            }
            case RUNNING -> {
                return next == PoolGroupStatus.DONE || next == PoolGroupStatus.FAILED;
            }
            case DONE -> {
                return next == PoolGroupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PoolGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "pool group", code);
    }

    public double netTotal() {
        return Math.round(weight * exposure * 100.0) / 100.0;
    }

    public PoolGroup copy() {
        return new PoolGroup(code, title, currency, exposure, category, source, weight, version, notes, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
