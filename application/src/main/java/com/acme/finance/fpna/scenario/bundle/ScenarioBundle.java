package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.text.Text;

/** One scenario bundle, with what the planners need to act on it. */
public final class ScenarioBundle {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final double score;
    private final String summary;
    private ScenarioBundleStatus status;

    public ScenarioBundle(
            String code,
            String name,
            int durationMinutes,
            double score,
            String summary,
            ScenarioBundleStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.score = score;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getScore() {
        return score;
    }

    public String getSummary() {
        return summary;
    }

    public ScenarioBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioBundleStatus status) {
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

    public boolean canMoveTo(ScenarioBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScenarioBundleStatus.GRANTED || next == ScenarioBundleStatus.EXPIRED;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) durationMinutes * score * 100.0) / 100.0;
    }

    public ScenarioBundle copy() {
        return new ScenarioBundle(code, name, durationMinutes, score, summary, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
