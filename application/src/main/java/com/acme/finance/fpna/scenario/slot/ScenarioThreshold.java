package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A scenario threshold as the scenario team keeps it. */
public final class ScenarioThreshold {
    private String code;
    private final String name;
    private final String externalRef;
    private final List<String> tags;
    private final int sequence;
    private double weight;
    private ScenarioThresholdStatus status;

    public ScenarioThreshold(
            String code,
            String name,
            String externalRef,
            List<String> tags,
            int sequence,
            double weight,
            ScenarioThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.tags = tags;
        this.sequence = sequence;
        this.weight = weight;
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

    public String getExternalRef() {
        return externalRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getSequence() {
        return sequence;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public ScenarioThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioThresholdStatus status) {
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

    public boolean canMoveTo(ScenarioThresholdStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ScenarioThresholdStatus.FAILED;
            }
            case DONE -> {
                return next == ScenarioThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round((weight + (double) sequence) * 100.0) / 100.0;
    }

    public ScenarioThreshold copy() {
        return new ScenarioThreshold(code, name, externalRef, tags, sequence, weight, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
