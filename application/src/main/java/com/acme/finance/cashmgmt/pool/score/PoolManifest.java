package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.text.Text;

/** A pool manifest as the pool team keeps it. */
public final class PoolManifest {
    private final String code;
    private final String name;
    private final String description;
    private final String source;
    private final String label;
    private final String summary;
    private final double amount;
    private PoolManifestStatus status;

    public PoolManifest(
            String code,
            String name,
            String description,
            String source,
            String label,
            String summary,
            double amount,
            PoolManifestStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.source = source;
        this.label = label;
        this.summary = summary;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public double getAmount() {
        return amount;
    }

    public PoolManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PoolManifestStatus status) {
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

    public boolean canMoveTo(PoolManifestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PoolManifestStatus.FAILED;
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

    public void moveTo(PoolManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public PoolManifest copy() {
        return new PoolManifest(code, name, description, source, label, summary, amount, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
