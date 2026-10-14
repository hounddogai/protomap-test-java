package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.text.Text;

/** The record of a elimination entry and its current status. */
public final class EliminationEntry {
    private String code;
    private String name;
    private final double ratio;
    private double weight;
    private String description;
    private EliminationEntryStatus status;

    public EliminationEntry(
            String code,
            String name,
            double ratio,
            double weight,
            String description,
            EliminationEntryStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.weight = weight;
        this.description = description;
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

    public double getRatio() {
        return ratio;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EliminationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == EliminationEntryStatus.REVOKED || next == EliminationEntryStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == EliminationEntryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(EliminationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedVolume() {
        return Math.round((ratio - weight) * 100.0) / 100.0;
    }

    public EliminationEntry copy() {
        return new EliminationEntry(code, name, ratio, weight, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
